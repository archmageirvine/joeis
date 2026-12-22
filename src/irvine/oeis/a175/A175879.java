package irvine.oeis.a175;

import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175879 Numbers arising from certain regular binary expansions.
 * @author Gregory Morse
 */
public class A175879 extends LambdaSequence {

  /** Construct the sequence. */
  public A175879() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, k -> new Q(n, k).floor().isOdd() ? Z.TWO.pow(Z.valueOf(k)
        .subtract(1)) : Z.ZERO));
  }
}
