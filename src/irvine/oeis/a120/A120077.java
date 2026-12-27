package irvine.oeis.a120;

import irvine.math.z.Z;

/**
 * A120077 Denominators of row sums of rational triangle A120072/A120073.
 * @author Gregory Morse
 */
public class A120077 extends A120076 {

  @Override
  public Z next() {
    return nextQ().den();
  }
}
