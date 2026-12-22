package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.a103.A103354;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284248 Every binary string w of length n has a subword of length a(n) that appears at least twice in w.
 * @author Gregory Morse
 */
public class A284248 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284248() {
    super(1, new A103354().skip(1), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
