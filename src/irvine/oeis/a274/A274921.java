package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274921 Spiral constructed on the nodes of the triangular net in which each new term is the least positive integer distinct from its neighbors.
 * @author Gregory Morse
 */
public class A274921 extends A274920 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
