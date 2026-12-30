package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A326179 Number of subsets of {1..n} containing n whose product is divisible by their sum.
 * @author Gregory Morse
 */
public class A326179 extends DifferenceSequence {

  /** Construct the sequence. */
  public A326179() {
    super(0, new PrependSequence(new A326156(), Z.ZERO));
  }
}
