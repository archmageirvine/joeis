package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001359;

/**
 * A249409.
 * @author Sean A. Irvine
 */
public class A087858 extends FilterSequence {

  /** Construct the sequence. */
  public A087858() {
    super(new A001359(), p -> Z.ONE.shiftLeft(p.longValueExact()).subtract(1).isProbablePrime());
  }
}
