package irvine.oeis.a401;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A401186 Total number of maximal independent vertex sets in all labeled graphs on n vertices.
 * @author Gregory Morse
 */
public class A401186 extends LambdaSequence {

  /** Construct the sequence. */
  public A401186() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k))
        .multiply(Z.ONE.shiftLeft(k).subtract(1).pow(Z.valueOf(n).subtract(k))).multiply(Z.TWO
        .pow(Functions.BINOMIAL.z(Z.valueOf(n).subtract(k), Z.TWO)))));
  }
}
