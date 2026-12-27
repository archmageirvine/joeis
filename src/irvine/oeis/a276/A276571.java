package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A276571 After a(0)=0, each n occurs A260734(n) times.
 * @author Gregory Morse
 */
public class A276571 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A276571() {
    super(0, new A276573(), Z::sqrt);
  }
}
