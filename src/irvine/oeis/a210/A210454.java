package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A210454 Cipolla pseudoprimes to base 2: (4^p-1)/3 for any prime p greater than 3.
 * @author Gregory Morse
 */
public class A210454 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A210454() {
    super(1, new A000040().skip(2), p -> Z.valueOf(4).pow(p.longValueExact()).subtract(1).divide(3));
  }
}
