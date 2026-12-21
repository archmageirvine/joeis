package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A331776 Number of regions in a "frame" of size n X n (see Comments for definition).
 * @author Gregory Morse
 */
public class A331776 extends LambdaSequence {

  /** Construct the sequence. */
  public A331776() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.FOUR : Z.valueOf(20).multiply(n).multiply(Z.valueOf(n).subtract(1))
        .add(Integers.SINGLETON.sum(2, n, i -> Functions.PHI.z(i).multiply(Z.valueOf(n).add(1)
        .subtract(i)).multiply(Z.TWO.multiply(n).add(2).subtract(i))).multiply(4)));
  }
}
