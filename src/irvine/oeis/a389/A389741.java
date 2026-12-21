package irvine.oeis.a389;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a011.A011782;
import irvine.oeis.a175.A175342;

/**
 * A389741 Number of integer compositions of n whose parts are not in arithmetic progression.
 * @author Gregory Morse
 */
public class A389741 extends Combiner {

  /** Construct the sequence. */
  public A389741() {
    super(0, new A011782(), new PrependSequence(0, new A175342(), Z.ONE), Z::subtract);
  }
}
