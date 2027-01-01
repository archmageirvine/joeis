package irvine.oeis.a140;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a033.A033676;

/**
 * A140269 Numbers n such that gcd((largest divisor of n that is &lt;= sqrt(n)), (smallest divisor of n that is &gt;=sqrt(n))) &gt; 1.
 * @author Gregory Morse
 */
public class A140269 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A140269() {
    super(1, 1, new A033676(), (n, d) -> !d.gcd(Z.valueOf(n).divide(d)).isOne());
  }
}
