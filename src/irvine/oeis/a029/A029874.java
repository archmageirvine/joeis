package irvine.oeis.a029;

import irvine.math.z.Z;

/**
 * A029874 Low temperature series for spin-1/2 Ising specific heat on 2D square lattice, divided by 8.
 * @author Gregory Morse
 */
public class A029874 extends A029872 {

  @Override
  public Z next() {
    return super.next().divide(8);
  }
}
