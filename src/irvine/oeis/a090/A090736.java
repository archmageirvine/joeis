package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a193.A193138;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090736 Number of positive integers &lt;= n that can be expressed as a sum of 2 coprime squares &gt; 0.
 * @author Gregory Morse
 */
public class A090736 extends PartialSumSequence {

  /** Construct the sequence. */
  public A090736() {
    super(1, new PrependSequence(1,
      new SimpleTransformSequence(3, new A193138(), k -> k.signum() == 0 ? Z.ZERO : Z.ONE), Z.ZERO, Z.ONE));
  }
}
