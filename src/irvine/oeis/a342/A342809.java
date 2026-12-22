package irvine.oeis.a342;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A342809 Numbers k such that k-1 and round(k/5) are both prime.
 * @author Gregory Morse
 */
public class A342809 extends FilterSequence {

  /** Construct the sequence. */
  public A342809() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.subtract(1).isProbablePrime() && new Q(n, 5).floor().add((n.mod(Z.valueOf(5))
        .compareTo(Z.valueOf(2)) > 0) ? Z.ONE : Z.ZERO).isProbablePrime());
  }
}
