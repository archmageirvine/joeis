package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.a219.A219889;
import irvine.oeis.transform.InverseEulerTransform;

/**
 * A307155 Number of connected, loopless 2-regular digraphs, no multiedges, on n nodes.
 * @author Gregory Morse
 */
public class A307155 extends InverseEulerTransform {

  /** Construct the sequence. */
  public A307155() {
    super(0, new A219889().prepend(0, 0), 0, Z.ONE);
  }
}
