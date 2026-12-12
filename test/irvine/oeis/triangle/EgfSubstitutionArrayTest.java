package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import junit.framework.TestCase;

/**
 * Tests for factorial-scaled repeated substitution.
 * @author Gregory Morse
 */
public class EgfSubstitutionArrayTest extends TestCase {

  public void testIteratedExponentialMinusOne() {
    final EgfSubstitutionArray seq = new EgfSubstitutionArray(1, 1, 0,
      new LambdaSequence(1, n -> Z.ONE), n -> n == 1 ? Z.ONE : Z.ZERO);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.valueOf(5), seq.matrixElement(3, 2));
  }

  public void testExponentialOfIterate() {
    final EgfSubstitutionArray seq = new EgfSubstitutionArray(0, 0, 0,
      new LambdaSequence(1, n -> Z.ONE), n -> Z.ONE);
    assertEquals(Z.ONE, seq.matrixElement(0, 10));
    assertEquals(Z.valueOf(12), seq.matrixElement(3, 2));
  }
}
