package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.PrependSequence;

/**
 * A255053 Least inverse of A255072; a(n) = smallest k such that A255072(k) = n.
 * @author Gregory Morse
 */
public class A255053 extends PartialSumSequence {

  /** Construct the sequence. */
  public A255053() {
    super(0, new PrependSequence(new A255054(), Z.ZERO));
  }
}
