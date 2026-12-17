package irvine.oeis.a325;

import irvine.math.graph.MatulaTree;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A325663Test extends TestCase {

  public void testPaths() {
    final A325663 seq = new A325663();
    for (int k = 1; k <= 500; ++k) {
      if (new MatulaTree(k).nodes().skip(1).allMatch(v -> v.outdegree() <= 1)) {
        assertEquals(k, seq.next().intValueExact());
      }
    }
  }
}
