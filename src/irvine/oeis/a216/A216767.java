package irvine.oeis.a216;

import irvine.math.z.Z;

/**
 * A216767 Denominators of partial sums of 1/A216765(n).
 * @author Gregory Morse
 */
public class A216767 extends A216766 {

  @Override
  public Z next() {
    return nextSum().den();
  }
}
