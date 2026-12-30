package irvine.oeis.a288;

import irvine.oeis.a286.A286294;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A288384 a(n) is the n-th term of the leading column of the right triangle in A274650 minus n.
 * @author Gregory Morse
 */
public class A288384 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A288384() {
    super(0, new A286294(), (n, v) -> v.subtract(n));
  }
}
