package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A389744 Number of integer compositions of n whose 0-prepended first differences are not all distinct.
 * @author Gregory Morse
 */
public class A389744 extends Combiner {

  /** Construct the sequence. */
  public A389744() {
    super(0, new A011782(), new A389601(), Z::subtract);
  }
}
