package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192775 The numbers n^2 as n runs through the numbers which are palindromes in base 2.
 * @author Gregory Morse
 */
public class A192775 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192775() {
    super(1, new A006995(), Z::square);
  }
}
