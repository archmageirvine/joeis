package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403405 Class numbers associated with A403403: a(n) is the class number of Q(sqrt(-A403403(n))).
 * @author Gregory Morse
 */
public class A403405 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403405() {
    super(1, new A403403(), d -> Z.valueOf(LongUtils.classNumber(-d.longValueExact())));
  }
}
