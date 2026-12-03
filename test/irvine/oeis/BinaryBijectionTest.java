package irvine.oeis;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a014.A014580;
import irvine.oeis.a193.A193231;
import irvine.oeis.memory.SequenceOrdinals;
import junit.framework.TestCase;

/**
 * Test that the two directions of each binary bijection are mutual inverses.
 * @author Gregory Morse
 */
public class BinaryBijectionTest extends TestCase {

  public void testOrdinals() {
    final SequenceOrdinals primes = new SequenceOrdinals(new A000040());
    assertEquals(Z.ZERO, primes.count(Z.ONE));
    assertEquals(Z.TWO, primes.at(Z.ONE));
    assertEquals(Z.SEVEN, primes.at(Z.FOUR));
    assertEquals(Z.THREE, primes.count(Z.SIX));
    assertEquals(Z.FOUR, primes.count(Z.SEVEN));
  }

  public void testBinaryFactorBijections() {
    for (final BinaryFactorBijection.Rule rule : BinaryFactorBijection.Rule.values()) {
      final BinaryFactorBijection forward = new BinaryFactorBijection(true, rule);
      final BinaryFactorBijection backward = new BinaryFactorBijection(false, rule);
      for (int n = 0; n <= 256; ++n) {
        final Z expected = Z.valueOf(n);
        assertEquals(expected, backward.a(forward.a(expected)));
        assertEquals(expected, forward.a(backward.a(expected)));
      }
    }
    assertEquals(Z.valueOf(192), new BinaryFactorBijection(true, BinaryFactorBijection.Rule.SHIFTED_EXPONENT).a(48));
  }

  public void testPairedPermutations() {
    final PairedOrdinalPermutation.Alphabet poly = PairedOrdinalPermutation.Alphabet.POLYNOMIAL;
    for (final PairedOrdinalPermutation.Alphabet alphabet : PairedOrdinalPermutation.Alphabet.values()) {
      final PairedOrdinalPermutation forward = new PairedOrdinalPermutation(0, poly, alphabet);
      final PairedOrdinalPermutation backward = new PairedOrdinalPermutation(0, alphabet, poly);
      for (int n = 0; n <= 256; ++n) {
        final Z expected = Z.valueOf(n);
        assertEquals(expected, backward.a(forward.a(expected)));
        assertEquals(expected, forward.a(backward.a(expected)));
      }
    }
  }

  public void testBalancedTernary() {
    for (int n = -500; n <= 500; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(value, BalancedTernaryCode.decode(BalancedTernaryCode.encode(value)));
    }
  }

  public void testBlueCode() {
    final A193231 blue = new A193231();
    for (int n = 0; n < 512; ++n) {
      final Z value = Z.valueOf(n);
      final Z image = BinaryPolynomial.substituteXPlusOne(value);
      assertEquals(blue.next(), image);
      assertEquals(value, BinaryPolynomial.substituteXPlusOne(image));
    }
  }

  public void testIrreducibleSieve() {
    final A014580 reference = new A014580();
    final BinaryIrreducibleSequence sieve = new BinaryIrreducibleSequence();
    for (int n = 0; n < 4096; ++n) {
      assertEquals(reference.next(), sieve.next());
    }
  }
}
