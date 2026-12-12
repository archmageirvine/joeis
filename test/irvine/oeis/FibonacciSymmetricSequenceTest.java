package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.FibonacciSymmetricSequence.Type;
import irvine.oeis.a003.A003714;
import irvine.oeis.a003.A003754;
import junit.framework.TestCase;

/**
 * Independent word scan for the ordered Fibonacci-symmetry generator.
 * @author Gregory Morse
 */
public class FibonacciSymmetricSequenceTest extends TestCase {

  private void compare(final Type type, final boolean dual, final boolean binary) {
    final Sequence full = dual ? new A003754() : new A003714();
    final Sequence selective = new FibonacciSymmetricSequence(type, dual, binary);
    for (int n = 0; n < 18000; ++n) {
      final String digits = full.next().toString(2);
      final int half = digits.length() / 2;
      final boolean ok = type == Type.PALINDROME ? palindrome(digits) : (digits.length() & 1) == 0
        && digits.substring(0, half).equals(digits.substring(half));
      if (ok && (!binary || palindrome(Integer.toBinaryString(n)))) {
        assertEquals(Z.valueOf(n), selective.next());
      }
    }
    assertTrue(selective.next().compareTo(Z.valueOf(18000)) >= 0);
  }

  private boolean palindrome(final String word) {
    return word.contentEquals(new StringBuilder(word).reverse());
  }

  public void testPalindromes() {
    compare(Type.PALINDROME, false, false);
    compare(Type.PALINDROME, true, false);
  }

  public void testBothBases() {
    compare(Type.PALINDROME, false, true);
    compare(Type.PALINDROME, true, true);
  }

  public void testRepeatedHalf() {
    compare(Type.REPEATED_HALF, false, false);
  }
}
