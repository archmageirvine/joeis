package irvine.oeis;

import irvine.math.graph.MatulaTree;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class MatulaBranchSequenceTest extends TestCase {

  public void testRepeatedLeaves() {
    final MatulaTree.Node v = new MatulaTree(4).root();
    assertTrue(MatulaBranchSequence.semiIdentity(v));
    assertFalse(MatulaBranchSequence.identity(v));
    assertFalse(MatulaBranchSequence.aperiodic(v));
    assertTrue(MatulaBranchSequence.uniformPower(v));
    assertFalse(MatulaBranchSequence.semiIdentity(new MatulaTree(9).root()));
  }

  public void testIntersection() {
    // The branch numbers 2, 3 and 4 have gcd 1, but 2 divides 4.
    final MatulaTree.Node v = new MatulaTree(3 * 5 * 7).root();
    assertTrue(MatulaBranchSequence.coprime(v));
    assertFalse(MatulaBranchSequence.disjoint(v));
    assertFalse(MatulaBranchSequence.stable(v));
    assertTrue(MatulaBranchSequence.identity(v));
  }
}
