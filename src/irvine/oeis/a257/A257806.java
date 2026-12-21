package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A257806 a(n) = A257808(n) - A257807(n).
 * @author Gregory Morse
 */
public class A257806 extends Combiner {

  /** Construct the sequence. */
  public A257806() {
    super(0, new A257808(), new A257807(), Z::subtract);
  }
}
