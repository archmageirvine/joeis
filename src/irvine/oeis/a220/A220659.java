package irvine.oeis.a220;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A220659 Irregular table: row n (n &gt;= 1) consists of numbers 0..A084558(n).
 * @author Gregory Morse
 */
public class A220659 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A220659() {
    super(0, DirectSequence.create(new A220657()), new A220658(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
