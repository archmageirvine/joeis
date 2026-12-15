package irvine.oeis.a223;

import irvine.math.graph.GraphFactory;
import irvine.math.z.Z;
import irvine.oeis.GridHomomorphisms;

/**
 * A223203
 * @author Gregory Morse
 */
public class A223203 extends GridHomomorphisms {

  /**
   * Construct the sequence.
   * @param width grid width, 0 for squares or -1 for the array
   */
  protected A223203(final int width) {
    // The dual graph is the dodecahedron.
    super(GraphFactory.petersen(10, 2), width);
  }

  /** Construct the sequence. */
  public A223203() {
    this(0);
  }

  @Override
  public Z next() {
    return super.next().divide(20);
  }
}
