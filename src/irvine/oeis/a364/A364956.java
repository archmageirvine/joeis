package irvine.oeis.a364;

/**
 * A364956 Numbers k such that A163511(k) is either k itself or its descendant in Doudna-tree, A005940 (or equally, in A163511-tree).
 * in A163511-tree).
 * @author Gregory Morse
 */
public class A364956 extends DoudnaRankFilter {

  /** Construct the sequence. */
  public A364956() {
    super(Rule.MIRROR_DESCENDANT);
  }
}
