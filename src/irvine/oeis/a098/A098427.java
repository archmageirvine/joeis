package irvine.oeis.a098;

import irvine.oeis.a063.A063723;

/**
 * A098427 Order of symmetry group of the five Platonic solids sorted on the number of faces (A053016).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A098427 extends A063723 {

  /** Construct the sequence. */
  public A098427() {
    super((p, q) -> 4L * edges(p, q));
  }
}
