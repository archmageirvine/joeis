package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.TwoParameterFormSequence;

/**
 * A173058 Leyland numbers (Cubes), a^b+b^a, a and b &gt; 1.
 * @author Georg Fischer
 */
public class A173058 extends FilterSequence {

  /** Construct the sequence. */
  public A173058() {
    super(1, new TwoParameterFormSequence(1, 2, 2, (a, b) -> a > b ? null : Z.valueOf(a).pow(b).add(Z.valueOf(b).pow(a))), CUBE);
  }
}
