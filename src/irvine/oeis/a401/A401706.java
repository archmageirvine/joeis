package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A401706 a(n) = n / A401705(n).
 * @author Gregory Morse
 */
public class A401706 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A401706() {
    super(1, new A401705(), (n, v) -> Z.valueOf(n).divide(v));
  }
}
