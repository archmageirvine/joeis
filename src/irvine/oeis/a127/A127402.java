package irvine.oeis.a127;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A127402 Number of points in a honeycomb net covered by a circular disk of diameter n if the center of the circle is chosen at the deep hole.
 * @author Gregory Morse
 */
public class A127402 extends LambdaSequence {

  /** Construct the sequence. */
  public A127402() {
    super(1, n ->
      Integers.SINGLETON.sum(Z.valueOf(n).negate().longValueExact(), n,
        i -> Integers.SINGLETON.sum(Z.valueOf(n).negate().longValueExact(), n, j -> ((Z.valueOf(i)
        .pow(2).add(Z.valueOf(i).multiply(j)).add(Z.valueOf(j).pow(2)).multiply(4).compareTo(Z.valueOf(n)
        .pow(2)) <= 0) && !Z.valueOf(i).subtract(j).mod(Z.THREE).equals(Z.ZERO)) ? Z.ONE : Z.ZERO)));
  }
}
