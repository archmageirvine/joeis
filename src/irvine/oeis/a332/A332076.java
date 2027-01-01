package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A332076 Indices n of odd numbers 2n+1 such that k + 2^m is prime, where k and m are the odd part and 2-valuation, respectively, of 2n.
 * @author Gregory Morse
 */
public class A332076 extends FilterSequence {

  /** Construct the sequence. */
  public A332076() {
    super(1, new A000027(), k -> {
      final Z b = Z.ONE.shiftLeft(k.getLowestSetBit());
      return k.divide(b).add(b.multiply2()).isProbablePrime();
    });
  }
}
