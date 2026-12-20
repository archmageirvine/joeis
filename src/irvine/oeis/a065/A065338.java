package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A065338 a(1) = 1, a(p) = p mod 4 for p prime and a(u * v) = a(u) * a(v) for u, v &gt; 0.
 * @author Sean A. Irvine
 */
public class A065338 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A065338() {
    super(1, (p, e) -> Z.valueOf(p.mod(4)).pow(e));
  }
}
