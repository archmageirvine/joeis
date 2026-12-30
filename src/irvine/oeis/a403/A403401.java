package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.a162.A162857;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403401 Class numbers associated with A162857: a(n) is the class number of Q(sqrt(-A162857(n))).
 * @author Gregory Morse
 */
public class A403401 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403401() {
    super(1, new A162857(), d -> Z.valueOf(LongUtils.classNumber(-d.longValueExact())));
  }
}
