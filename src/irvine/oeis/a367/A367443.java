package irvine.oeis.a367;

import irvine.math.lattice.Lattices;
import irvine.math.lattice.PolyominoCode;
import irvine.math.z.Z;
import irvine.oeis.a246.A246521;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A367443 a(n) is the number of free polyominoes that can be obtained from the polyomino with binary code A246521(n+1) by adding one cell.
 * A246521(n+1) by adding one cell.
 * @author Gregory Morse
 */
public class A367443 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A367443() {
    super(1, new A246521().skip(1),
      k -> Z.valueOf(PolyominoCode.children(PolyominoCode.decode(k), Lattices.Z2, true).size()));
  }
}
