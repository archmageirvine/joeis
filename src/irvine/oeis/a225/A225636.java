package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000793;

/**
 * A225636 a(n) = A225627(n)/A000793(n).
 * @author Gregory Morse
 */
public class A225636 extends Combiner {

  /** Construct the sequence. */
  public A225636() {
    super(0, new A225627(), new A000793(), Z::divide);
  }
}
