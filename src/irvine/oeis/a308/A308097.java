package irvine.oeis.a308;

import irvine.math.z.Z;

/**
 * A308097 Take the integer-sided triangles with perimeter n and integer area. Then a(n) is the sum of the areas of all the triangles and the squares on their sides.
 * @author Gregory Morse
 */
public class A308097 extends A308091 {

  @Override
  protected Z weight(final long a, final long b, final long c) {
    final Z area = super.weight(a, b, c);
    return area.isZero() ? Z.ZERO : area.add(Z.valueOf(a).square()).add(Z.valueOf(b).square()).add(Z.valueOf(c).square());
  }
}
