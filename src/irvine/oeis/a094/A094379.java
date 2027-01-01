package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.PrependSequence;
import irvine.oeis.a402.A402214;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A094379 Least number having exactly n representations as ab+ac+bc with 1 &lt;= a &lt;= b &lt;= c.
 * @author Sean A. Irvine
 */
public class A094379 extends PrependSequence {

  /** Construct the sequence. */
  public A094379() {
    super(0, new SimpleTransformSequence(new A402214(), Z::divide2), 1);
  }
}
