package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.a184.A184197;

/**
 * A209553 T(n,k)=1/4 the number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having exactly two distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209553 extends A184197 {

  @Override
  public Z matrixElement(final int n, final int k) {
    // Two distinct differences summing around a square must be opposite
    // or in ratio -3. An edge of magnitude 2 thus forces a checkerboard
    // with four choices. Otherwise parities alternate (two choices).
    // For either parity, encode 1 and 2 as inner, 0 and 3 as outer.
    // Of the 16 patterns only those with a single inner cell fail.
    return super.matrixElement(n, k).add(1);
  }
}
