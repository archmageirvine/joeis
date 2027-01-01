package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a033.A033676;

/**
 * A166401 Positive integers n where (the largest divisor of n that is &lt;= sqrt(n)) divides (the smallest divisor of n that is &gt;= sqrt(n)).
 * @author Gregory Morse
 */
public class A166401 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A166401() {
    super(1, 1, new A033676(), (n, d) -> Z.valueOf(n).mod(d.square()).isZero());
  }
}
