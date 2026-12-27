package irvine.oeis.a029;

import irvine.math.z.Z;

/**
 * A029873 Low temperature series for spin-1/2 Ising specific heat on 2D square lattice, multiplied by 4.
 * @author Gregory Morse
 */
public class A029873 extends A029872 {

  @Override
  public Z next() {
    return super.next().multiply(4);
  }
}
