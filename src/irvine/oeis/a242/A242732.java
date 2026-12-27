package irvine.oeis.a242;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A242732 Number of edges of Johnson solids in the order given by Johnson.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242732 extends FiniteSequence {

  /** Construct the sequence. */
  public A242732() {
    super(1, FINITE, new int[0]);
    final A242731 faces = new A242731();
    final A242733 vertices = new A242733();
    Z f;
    while ((f = faces.next()) != null) {
      add(f.add(vertices.next()).subtract(2));
    }
  }
}
