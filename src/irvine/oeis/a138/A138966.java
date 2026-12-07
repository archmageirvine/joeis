package irvine.oeis.a138;

import irvine.math.z.Z;
import irvine.oeis.a113.A113646;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A138966 a(n) = n + (smallest composite &gt; n).
 * @author Gregory Morse
 */
public class A138966 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A138966() {
    super(1, new A113646().skip(1), (n, v) -> Z.valueOf(n).add(v));
  }
}
