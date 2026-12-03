package irvine.oeis.triangle;

/**
 * A row transformation that needs the corresponding source row fully evaluated.
 * @author Gregory Morse
 */
public abstract class CompletedTriangleView extends CompletedRowTriangle {

  protected final Triangle mSource;

  /**
   * Construct the transformation.
   * @param source triangle to transform
   */
  protected CompletedTriangleView(final Triangle source) {
    mSource = source;
  }

  @Override
  protected final void addRow() {
    super.addRow();
    for (int k = 0; k <= mRow; ++k) {
      mSource.next();
    }
  }
}
