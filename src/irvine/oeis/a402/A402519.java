package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a073.A073039;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402519 a(n) = the smallest number k such that k * n is in A025487.
 * @author Gregory Morse
 */
public class A402519 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402519() {
    super(1, new A073039(), (n, v) -> v.divide(Z.valueOf(n)));
  }
}
