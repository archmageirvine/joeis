package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402577 allocated for Nguyen Trong Nhan.
 * @author Sean A. Irvine
 */
public class A402577 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A402577() {
    super(1, new A000040(), p -> Functions.FACTORIAL.z(p.add(1)));
  }
}
