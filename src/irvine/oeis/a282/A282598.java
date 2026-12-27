package irvine.oeis.a282;

import irvine.oeis.a063.A063723;

/**
 * A282598 Minimal number of cuts along the edges of n-th Platonic solid required to unfold the net of the solid into the plane, in the order tetrahedron, cube, octahedron, dodecahedron, icosahedron.
 * @author Georg Fischer, Gregory Morse
 */
public class A282598 extends A063723 {

  /** Construct the sequence. */
  public A282598() {
    super((p, q) -> 2L * edges(p, q) / q - 1);
  }
}
