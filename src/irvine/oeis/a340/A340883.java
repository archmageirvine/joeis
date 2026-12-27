package irvine.oeis.a340;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340883 Row sums of A340882.
 * @author Gregory Morse
 */
public class A340883 extends LambdaSequence {

  /** Construct the sequence. */
  public A340883() {
    super(1, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(), k -> Z.TWO.pow(Z.valueOf(k)
        .square()).multiply(Integers.SINGLETON.product(Z.valueOf(k).add(1).longValueExact(), Z.valueOf(n)
        .subtract(1).longValueExact(), j -> Z.TWO.pow(Z.TWO.multiply(j)).subtract(1)))));
  }
}
