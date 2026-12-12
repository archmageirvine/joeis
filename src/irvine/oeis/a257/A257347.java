package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.CoprimeSpiral;

/**
 * A257347 1 followed by the numbers successively added to the four arms of the spirals in A257329, A257330, A257331, A257332.
 * @author Gregory Morse
 */
public class A257347 extends CoprimeSpiral {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A257347() {
    super(true, Distinct.GLOBAL, -1);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    return super.next();
  }
}
