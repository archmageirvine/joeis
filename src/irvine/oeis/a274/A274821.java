package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274821 Hexagonal spiral constructed on the nodes of the infinite triangular net in which each term is the least positive integer such that no diagonal contains a repeated term.
 * @author Gregory Morse
 */
public class A274821 extends A274820 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
