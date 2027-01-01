package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002808;

/**
 * A156059 Composite numbers whose binary representation reads as decimal prime.
 * @author Gregory Morse
 */
public class A156059 extends FilterSequence {

  /** Construct the sequence. */
  public A156059() {
    super(1, new A002808(), n -> new Z(n.toString(2)).isProbablePrime());
  }
}
