package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a007.A007862;
import irvine.oeis.a011.A011782;

/**
 * A389742 Number of integer compositions of n whose 0-prepended first differences are not all equal.
 * @author Gregory Morse
 */
public class A389742 extends Combiner {

  /** Construct the sequence. */
  public A389742() {
    super(0, new A011782(), new PrependSequence(0, new A007862(), Z.ONE), Z::subtract);
  }
}
