package irvine.oeis.a335;

import irvine.math.lattice.PolyominoCode;
import irvine.math.z.Z;
import irvine.oeis.a246.A246521;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A335573 a(n) is the number of fixed polyominoes corresponding to the free polyomino represented by A246521(n).
 * @author Gregory Morse
 */
public class A335573 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A335573() {
    super(1, new A246521(), k -> Z.valueOf(PolyominoCode.orientations(PolyominoCode.decode(k)).size()));
  }
}
