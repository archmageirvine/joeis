package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a289.A289234;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331172 a(n) = min(n, A289234(n)), where A289234 is primorial base "reciprocal" flip.
 * @author Gregory Morse
 */
public class A331172 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331172() {
    super(0, new A289234(), (n, v) -> Z.valueOf(n).min(v));
  }
}
