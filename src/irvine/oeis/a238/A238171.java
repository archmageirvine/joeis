package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.a257.A257105;

/**
 * A238171 Numbers n such that n+(n+1) = n'+(n+1)', where n' is the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A238171 extends A257105 {

  /** Construct the sequence. */
  public A238171() {
    super(1);
  }

  @Override
  protected boolean accept(final long n, final Z d, final Z e) {
    return d.add(e).equals(Z.valueOf(n).multiply2().add(1));
  }
}
