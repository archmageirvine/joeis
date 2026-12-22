package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A136155 Composites one larger than a prime and with exactly two or three distinct prime factors.
 * @author Gregory Morse
 */
public class A136155 extends FilterSequence {

  /** Construct the sequence. */
  public A136155() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(6)), n ->
      n.subtract(1).isProbablePrime() && (Functions.OMEGA.z(n).equals(Z.valueOf(2)) || Functions.OMEGA.z(n).equals(Z.valueOf(3))));
  }
}
