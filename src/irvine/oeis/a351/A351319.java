package irvine.oeis.a351;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351319 a(n) = floor(n/k), where k is the nearest square to n.
 * @author Gregory Morse
 */
public class A351319 extends LambdaSequence {

  /** Construct the sequence. */
  public A351319() {
    super(1, n ->
      new Q(n, (Z.valueOf(n).subtract(Z.valueOf(n).sqrt().square())
        .compareTo(Z.valueOf(n).sqrt()) > 0 ? Z.valueOf(n).sqrt().add(1) : Z.valueOf(n).sqrt())
        .square()).floor());
  }
}
