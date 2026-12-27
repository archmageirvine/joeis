package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A344182 a(n) = A344026(n) XOR A344028(n).
 * @author Gregory Morse
 */
public class A344182 extends Combiner {

  /** Construct the sequence. */
  public A344182() {
    super(0, new A344026(), new A344028(), Z::xor);
  }
}
