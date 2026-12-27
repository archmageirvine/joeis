package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.a237.A237048;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A347579 Irregular triangle read by rows: T(n,k) = 1 iff there is no partition of n into exactly k consecutive parts, for n &gt;= 1, 1 &lt;= k &lt;= A003056(n).
 * @author Gregory Morse
 */
public class A347579 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A347579() {
    super(new A237048(), Z.ONE::subtract);
  }
}
